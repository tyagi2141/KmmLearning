import SwiftUI
import Shared

struct ContentView: View {
    @State private var showContent = false
    
    @ObservedObject var viewmodel : ViewModel
    
    var body: some View {
        
      
        List(viewmodel.users, id: \.self) { user in
            if let name = user.name {
                VStack{
                    Spacer()
                    HStack{
                        AsyncImage(url: URL(string: user.picture!.thumbnail!)).frame(width: 50 ,height: 50).clipShape(RoundedRectangle(cornerSize:  CGSize(width: 10, height: 10)))
                        
                        VStack(alignment: .leading, content: {
                            Text("\(name.first ?? "FirstName")")
                            Text("\(name.last ?? "LastName")")

                        })
                    }
                    Spacer()
                }
            }
        }.onAppear{
            self.viewmodel.observeDataFlow()
        }
       
        
           }
}

extension ContentView {
    @MainActor
    class ViewModel: ObservableObject {
        private let homeRepository = HomeRepository()
        
        @Published var users: [Results] = []
        
        func observeDataFlow() {
            Task {
                
                    // With SKIE, Flow is exposed as AsyncSequence directly!
                    for try await user in homeRepository.getUser() {
                        
                        // Convert Kotlin List to Swift Array
                        let swiftList = user.map { $0 as! Results }
                        self.users.append(contentsOf: swiftList)
                    }
                 
                
            }
        }
        
    }
}


