import './app.css'
import EmployeeComponent from './Componenets/EmployeeComponent'
import FooterComponent from "./Componenets/FooterComponent"
import HeaderComponent from "./Componenets/HeaderComponent"
import ListEmployeeComponent from "./Componenets/ListEmployeeComponent"
import{ BrowserRouter,Route,Routes} from 'react-router-dom'

function App() {
  

  return (
    <>
    <BrowserRouter>
    <HeaderComponent />
    <Routes>
      //http://localhost:3000
      <Route path='/'  element={<ListEmployeeComponent />}></Route>


      //http://localhost:3000/employees
      <Route path='/employees' element={<ListEmployeeComponent />}></Route>
      
      //http://localhost:3000/add-employees
      <Route path='/add-employee' element={<EmployeeComponent />}></Route>


//http://localhost:3000/update-employee/1
      <Route path='/update-employee/:id' element={<EmployeeComponent />}></Route>
      </Routes>
      <FooterComponent />
      
      </BrowserRouter>
      
    </>
  )
}

export default App
